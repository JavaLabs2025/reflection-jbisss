package org.example.generator;

import java.lang.reflect.*;
import java.util.*;
import java.util.stream.Collectors;

public class ComplexGenerator implements IGenerator {

    private static final int NUMERIC_BOUND = 1000;
    private static final int BYTE_BOUND = 256;
    private static final int ALPHABET_BOUND = 26;

    private static final int RECURSION_BOUND = 5;
    private static final int SEVERAL_VALUES_BOUND = 10;

    private class RandomInvocationHandler implements InvocationHandler {

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) {
            Class<?> returnType = method.getReturnType();
            return setRandomValueForParameter(returnType, returnType, 0);
        }
    }

    @Override
    public Object generateValueOfType(Class<?> clazz) {
        if (!isGeneratable(clazz)) return null;
        if (clazz.isInterface()) return handleInterface(clazz);
        return handleClass(clazz, 0);
    }

    private boolean isGeneratable(Class<?> clazz) {
        return !Arrays.stream(clazz.getAnnotations())
                .filter(it -> it instanceof Generatable)
                .collect(Collectors.toSet()).isEmpty();
    }

    private Object handleInterface(Class<?> iClass) {
        return Proxy.newProxyInstance(
                iClass.getClassLoader(),
                new Class[]{iClass},
                new RandomInvocationHandler()
        );
    }

    private Object handleClass(Class<?> clazz, int recursionLevel) {
        if (recursionLevel > RECURSION_BOUND) return null;
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();

        int randomConstructorIndex = new Random().nextInt(constructors.length);
        Constructor<?> randomConstructor = constructors[randomConstructorIndex];
        return defineParameterTypeAndCreateObject(randomConstructor, recursionLevel);
    }

    private Object defineParameterTypeAndCreateObject(Constructor<?> constructor, int recursionLevel) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();

        Object[] parametersValues = new Object[parameterTypes.length];
        for (int i = 0; i < parametersValues.length; i++) {
            parametersValues[i] = setRandomValueForParameter(parameterTypes[i], genericParameterTypes[i], recursionLevel);
        }
        Object newInstance;
        try {
            newInstance = constructor.newInstance(parametersValues);
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
        return newInstance;
    }

    private Object setRandomValueForParameter(Class<?> parameterType, Type genericType, int recursionLevel) {
        Random random = new Random();
        if (parameterType == boolean.class || parameterType == Boolean.class) return random.nextBoolean();
        if (parameterType == byte.class || parameterType == Byte.class) return random.nextInt(BYTE_BOUND);
        if (parameterType == int.class || parameterType == Integer.class) return random.nextInt(NUMERIC_BOUND);
        if (parameterType == long.class || parameterType == Long.class) return random.nextLong(NUMERIC_BOUND);
        if (parameterType == double.class || parameterType == Double.class) return random.nextDouble(NUMERIC_BOUND);
        if (parameterType == float.class || parameterType == Float.class) return random.nextFloat(NUMERIC_BOUND);
        if (parameterType == char.class || parameterType == Character.class) return 'a' + random.nextInt(ALPHABET_BOUND);
        if (parameterType == String.class) return generateRandomString();

        int severalValuesLength = new Random().nextInt(SEVERAL_VALUES_BOUND);
        if (parameterType.isArray()) {
            Class<?> componentType = parameterType.getComponentType();
            Object array = Array.newInstance(componentType, severalValuesLength);
            for (int i = 0; i < severalValuesLength; i++) {
                Array.set(array, i, handleClass(componentType, recursionLevel));
            }
            return array;
        }

        if (Collection.class.isAssignableFrom(parameterType)) {
            List<Object> list = new ArrayList<>();
            if (genericType instanceof ParameterizedType parameterizedType) {
                Type actualTypeArgument = parameterizedType.getActualTypeArguments()[0];
                Class<?> elementClass = (Class<?>) actualTypeArgument;
                for (int i = 0; i < severalValuesLength; i++) {
                    list.add(handleClass(elementClass, recursionLevel));
                }
            }
            return list;
        }

        return handleClass(parameterType, recursionLevel + 1);
    }

    private Object generateRandomString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            stringBuilder.append(Character.toChars('A' + new Random().nextInt(26))[0]);
        }
        return stringBuilder.toString();
    }
}

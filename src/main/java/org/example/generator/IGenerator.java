package org.example.generator;

import java.lang.reflect.InvocationTargetException;

public interface IGenerator {

    public Object generateValueOfType(Class<?> clazz) throws InvocationTargetException, InstantiationException, IllegalAccessException;
}

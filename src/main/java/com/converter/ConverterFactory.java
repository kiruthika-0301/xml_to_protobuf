package com.converter;

public class ConverterFactory {
    public static XMLToProtobufConverter getXmlToProtobufConverter(){
        return new XMLToProtobufConverterImpl();
    }

    
}

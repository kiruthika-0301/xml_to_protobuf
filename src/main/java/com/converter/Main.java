package com.converter;

import com.google.protobuf.Message;
import java.io.File;
import com.example.ProductOuterClass.Product;

public class Main {
    public static void main(String[] args) throws Exception{

        XMLToProtobufConverter converter=ConverterFactory.getXmlToProtobufConverter();
        File XmlFile=new File("test/sample1.xml");
        Message.Builder builder=Product.newBuilder();
        Message result= converter.convertXml(XmlFile, builder.build());
        System.out.println("Converting Message...");
        System.out.println(result);


    }
    
}

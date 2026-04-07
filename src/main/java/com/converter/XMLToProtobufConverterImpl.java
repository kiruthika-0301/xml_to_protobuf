package com.converter;

import com.google.protobuf.Message;
import com.google.protobuf.Descriptors;

import org.w3c.dom.*;
import javax.xml.parsers.*;

import java.io.File;

public class XMLToProtobufConverterImpl implements XMLToProtobufConverter {

    public Message convertXml(File xmlFile, Message msg) throws Exception {

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(xmlFile);

        Element root = doc.getDocumentElement();

        Message.Builder builderMsg = msg.toBuilder();

        parseElement(root, builderMsg);

        return builderMsg.build();
    }

    private void parseElement(Element element, Message.Builder builder) {

        Descriptors.Descriptor descriptor = builder.getDescriptorForType();
        NamedNodeMap attrs = element.getAttributes();

for (int i = 0; i < attrs.getLength(); i++) {

    Node attr = attrs.item(i);

    Descriptors.FieldDescriptor field =
        descriptor.findFieldByName(attr.getNodeName());

    if (field != null) {
        builder.setField(field, attr.getNodeValue());
    }
}

        NodeList children = element.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {

            Node node = children.item(i);

            if (node instanceof Element) {

                Element child = (Element) node;

                String fieldName = child.getNodeName();

                Descriptors.FieldDescriptor field =
                        descriptor.findFieldByName(fieldName);

                if (field == null)
                    continue;

                String value = child.getTextContent().trim();
                if (field.isRepeated()) {

    NodeList tagList = child.getChildNodes();

    for (int j = 0; j < tagList.getLength(); j++) {

        Node tagNode = tagList.item(j);

        if (tagNode instanceof Element) {

            String tagValue = tagNode.getTextContent().trim();

            builder.addRepeatedField(field, tagValue);
        }
    }

    continue;
}

                switch (field.getJavaType()) {

    case STRING:
        if (field.isRepeated()) {
            builder.addRepeatedField(field, value);
        } else {
            builder.setField(field, value);
        }
        break;

    case DOUBLE:
    if (field.isRepeated()) {
        builder.addRepeatedField(field, Double.parseDouble(value));
    } else {
        builder.setField(field, Double.parseDouble(value));
    }
    break;

    case INT:
        if (field.isRepeated()) {
            builder.addRepeatedField(field, Integer.parseInt(value));
        } else {
            builder.setField(field, Integer.parseInt(value));
        }
        break;

    case BOOLEAN:
        if (field.isRepeated()) {
            builder.addRepeatedField(field, Boolean.parseBoolean(value));
        } else {
            builder.setField(field, Boolean.parseBoolean(value));
        }
        break;

    case MESSAGE:

        Message.Builder nested =
                builder.newBuilderForField(field);

        parseElement(child, nested);

        if (field.isRepeated()) {
            builder.addRepeatedField(field, nested.build());
        } else {
            builder.setField(field, nested.build());
        }

        break;

    default:
        break;
}
            }
        }
    }
}
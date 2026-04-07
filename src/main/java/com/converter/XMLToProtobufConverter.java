package com.converter;

import com.google.protobuf.Message;
import java.io.File;

public interface XMLToProtobufConverter {

    Message convertXml(File Xml,Message msg) throws Exception;
}

    


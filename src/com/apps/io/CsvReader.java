package com.apps.io;
import java.io.IOException;
import java.util.List;

public abstract class CsvReader<T> 
{

    public abstract List<T> read(String filePath) throws IOException, Exception;
}


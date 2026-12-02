package com.example;

import org.apache.commons.lang3.StringUtils;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

        // Ejemplo de uso de org.apache.commons.lang3.StringUtils
        String texto = "  Hola Maven con commons-lang3  ";
        System.out.println( "Texto original: [" + texto + "]" );
        System.out.println( "Texto sin espacios (trim): [" + StringUtils.trim( texto ) + "]" );
        System.out.println( "¿Está vacío? " + StringUtils.isBlank( texto ) );
        System.out.println( "Invertido: " + StringUtils.reverse( StringUtils.trim( texto ) ) );
        System.out.println( "Capitalizado: " + StringUtils.capitalize( "maven" ) );
    }
}

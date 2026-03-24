package com.cuento.model;


import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LectorLexico {
    public String analizar(String texto) {

        String fecha = "\\b(0?[1-9]|[12][0-9]|3[01])[-/](0?[1-9]|1[0-2])[-/]((19\\d{2}|20\\d{2}|2100)|[1-9]\\d)\\b";
        String hora = "((0?[1-9]|1[0-2]):[0-5]\\d\\s?(AM|PM|am|pm))|(([01]\\d|2[0-3]):[0-5]\\d)";
        String ignoradas = ex();

        //Tomamos el primer nombre
        String palabraValida = "(?!\\b(" + ignoradas + ")\\b)\\b[A-ZÁÉÍÓÚÑ][a-záéíóúñ]{2,41}\\b";
        // El {1,3} significa que buscará nombres de 2, 3 o 4 palabras en total.
        String nombre = "\\b" + palabraValida + "(?:\\s+" + palabraValida + "){1,3}\\b";
        String moneda = "(\\$(?:\\d{1,3}(?:,\\d{3})*|\\d+)(?:\\.\\d{1,2})?(?![0-9,]))|" +
                "(€\\s?(?:\\d{1,3}(?:,\\d{3})*|\\d+)(?:\\.\\d{1,2})?(?![0-9,]))|" +
                "((?<![0-9.,])(?:\\d{1,3}(?:,\\d{3})*(?:\\.\\d{1,2})?|\\d+(?:[.,]\\d{1,2})?)\\s?€)";
        String num = "\\+52\\s?(?:[1-9]\\d[\\s-]?\\d{4}[\\s-]?\\d{4}|[1-9]\\d{2}[\\s-]?\\d{3}[\\s-]?\\d{4})(?!\\d)";


        Pattern pFecha = Pattern.compile(fecha);
        Pattern pHora = Pattern.compile(hora);
        Pattern pNombre = Pattern.compile(nombre);
        Pattern pMoneda = Pattern.compile(moneda);
        Pattern pNum = Pattern.compile(num);

        Matcher mFecha = pFecha.matcher(texto);
        Matcher mHora = pHora.matcher(texto);
        Matcher mNombre = pNombre.matcher(texto);
        Matcher mMoneda = pMoneda.matcher(texto);
        Matcher mNum = pNum.matcher(texto);

        int contFecha = 0;
        int contHora = 0;
        int contNombre = 0;
        int contMoneda = 0;
        int contNum = 0;


        StringBuilder encontradosFecha = new StringBuilder();
        StringBuilder encontradosHora = new StringBuilder();
        StringBuilder encontradosNombre = new StringBuilder();
        StringBuilder encontradosMoneda = new StringBuilder();
        StringBuilder encontradosNum = new StringBuilder();

        while (mFecha.find()) {
            contFecha++;
            encontradosFecha.append(contFecha).append(": ").append(mFecha.group()).append("\n");
        }

        while (mHora.find()) {
            contHora++;
            encontradosHora.append(contHora).append(": ").append(mHora.group()).append("\n");
        }

        while (mNombre.find()) {
            contNombre++;
            encontradosNombre.append(contNombre).append(": ").append(mNombre.group()).append("\n");
        }

        while (mMoneda.find()) {
            contMoneda++;
            encontradosMoneda.append(contMoneda).append(": ").append(mMoneda.group()).append("\n");
        }

        while (mNum.find()) {
            contNum++;
            encontradosNum.append(contNum).append(": ").append(mNum.group()).append("\n");
        }



        //Quitar comas o puntos o basura al final de los resultados
        if (encontradosFecha.length() >= 1) {
            encontradosFecha.setLength(encontradosFecha.length() - 1);
        }

        if (encontradosHora.length() >= 1) {
            encontradosHora.setLength(encontradosHora.length() - 1);
        }

        if (encontradosNombre.length() >= 1) {
            encontradosNombre.setLength(encontradosNombre.length() - 1);
        }

        if (encontradosMoneda.length() >= 1) {
            encontradosMoneda.setLength(encontradosMoneda.length() - 1);
        }

        if (encontradosNum.length() >= 1) {
            encontradosNum.setLength(encontradosNum.length() - 1);
        }

        if (contFecha > 0 || contHora > 0 || contNombre > 0 || contMoneda > 0 || contNum > 0 ) {
            return "Fechas encontradas: ("+ contFecha + ") \n" + encontradosFecha.toString() +
                    "\n\nHoras encontradas: ("+ contHora + ")\n" + encontradosHora.toString() +
                    "\n\nNombres encontrados:("+ contNombre +")\n" + encontradosNombre.toString() +
                    "\n\nMonedas encontradas:("+ contMoneda +")\n" + encontradosMoneda.toString() +
                    "\n\nNumero de Wpp encontrados:("+ contNum +")\n" + encontradosNum.toString();
        } else {
            return "No se encontraron coincidencias.";
        }
    }

    private String ex(){
                // Artículos y Pronombres
        return "El|La|Los|Las|Un|Una|Unos|Unas|Yo|Tu|Tú|Él|Ella|Ellos|Ellas|Nosotros|Nos|Usted|Ustedes|" +
                "Este|Esta|Estos|Estas|Ese|Esa|Esos|Esas|Esto|Eso|Aquel|Aquella|Aquellos|Aquellas|Aqu|" +
                "Mi|Mis|Su|Sus|Nuestro|Nuestra|Qué|Quien|Quienes|" +

                // Preposiciones y Conjunciones
                "Con|Contra|Desde|Entre|Hacia|Hasta|Para|Por|Según|Sin|Sobre|Tras|Pero|Aunque|Sino|Porque|" +

                // Adverbios, Cantidades y Tiempo
                "Todo|Todos|Toda|Todas|Nada|Algo|Más|Mas|Menos|Muy|Mucho|Mucha|Muchos|Muchas|Poco|Poca|Pocos|Pocas|" +
                "Bien|Mal|Tal|Ya|Así|También|Tampoco|Siempre|Nunca|Jamás|Hoy|Ayer|Mañana|Ahora|Entonces|Luego|" +
                "Después|Mientras|Como|Cuando|Donde|Aquí|Ahí|Allí|Allá|Día|Mes|Año|" +

                // Verbos muy comunes al inicio de oración (Ser, Estar, Hacer, Tener, Ir)
                "Es|Son|Fui|Fue|Fueron|Era|Eran|Ser|Será|Serán|Está|Están|Estaba|Estaban|Estar|Estará|" +
                "Hay|Había|Hubo|Haber|Tiene|Tienen|Tenía|Tenían|Tener|Tendrán|Hace|Hacen|Hacía|Hacer|" +
                "Va|Van|Iba|Iban|Ir|Dijo|Dieron|Vio|Dio|" +

                // Tus palabras originales y específicas del cuento
                "Sol|Mar|Pan|Paz|Luz|Voz|Oso|Ave|Río|Rio|Hoz|Puebla|Intrigado";
    }
}

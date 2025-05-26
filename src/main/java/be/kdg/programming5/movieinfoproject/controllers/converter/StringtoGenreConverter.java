package be.kdg.programming5.movieinfoproject.controllers.converter;


import be.kdg.programming5.movieinfoproject.domain.Genre;
import org.springframework.core.convert.converter.Converter;

public class StringtoGenreConverter implements Converter<String, Genre> {

    public Genre convert(String source) {
        if (source.toUpperCase().startsWith("ACT")) {return Genre.ACTION;}
        if (source.toUpperCase().startsWith("DRA")) {return Genre.DRAMA;}
        if (source.toUpperCase().startsWith("COM")) {return Genre.COMEDY;}
        if (source.toUpperCase().startsWith("THR")) {return Genre.THRILLER;}
        if (source.toUpperCase().startsWith("HOR")) {return Genre.HORROR;}
        if (source.toUpperCase().startsWith("DOC")) {return Genre.DOCUMENTARY;}
        return Genre.valueOf(source.toUpperCase());
    }

}

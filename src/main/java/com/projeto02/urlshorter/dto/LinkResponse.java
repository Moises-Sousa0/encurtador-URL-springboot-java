package com.projeto02.urlshorter.dto;

public class LinkResponse {
    private String linkOriginal;
    private String codigoCurto;
    private String linkCurto;

    public LinkResponse(String linkOriginal, String codigoCurto, String linkCurto) {
        this.linkOriginal = linkOriginal;
        this.codigoCurto = codigoCurto;
        this.linkCurto = linkCurto;
    }

    public String getLinkOriginal() {
        return linkOriginal;
    }

    public String getCodigoCurto() {
        return codigoCurto;
    }

    public String getLinkCurto() {
        return linkCurto;
    }
}

package com.memdex;

import lombok.extern.java.Log;

/** Entry point for the memdex in-memory betting exchange. */
@Log
public final class Memdex {

    private Memdex() {
    }

    public static void main(String[] args) {
        log.info("memdex starting");
    }
}

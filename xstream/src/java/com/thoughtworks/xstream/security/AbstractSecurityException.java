/*
 * Copyright (C) 2021 XStream Committers.
 * All rights reserved.
 *
 * Created on 21. September 2021 by Joerg Schaible
 */
package com.thoughtworks.xstream.security;

import com.thoughtworks.xstream.XStreamException;


/**
 * General base class for a Security Exception in XStream.
 * 
 * @see <a href="https://x-stream.github.io/CVE-2021-43859.html">CVE-2021-43859</a>
 */
public abstract class AbstractSecurityException extends XStreamException {
    private static final long serialVersionUID = 20210921L;

    /**
     * Constructs a SecurityException.
     * @param message the exception message
     */
    public AbstractSecurityException(final String message) {
        super(message);
    }
}

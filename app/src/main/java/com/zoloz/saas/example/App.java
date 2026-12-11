package com.zoloz.saas.example;

import android.app.Application;

import com.alibaba.fastjson.parser.ParserConfig;

/**
 * Demo application entry. Guarantees fastjson runs in safeMode (no @type
 * auto-deserialization) for the whole process.
 *
 * <p>NOTE for readers copying this demo: fastjson globals are captured when
 * the parser classes are first loaded, so the property below MUST be set
 * before the first JSON call. An Application class is the earliest
 * application-controlled code in an Android process, which is why this
 * init lives here rather than inside the Activity.</p>
 */
public class App extends Application {

    static {
        // The real switch (read once when fastjson2's ObjectReaderProvider
        // initializes). Must run before any fastjson class is loaded.
        System.setProperty("fastjson2.parser.safeMode", "true");

        // Explicit marker for static security scanners (STC gene
        // FastjsonParseMethodUsed / bug 2433652094). In this fastjson build
        // (2.0.21.android, v1-compatible API over fastjson2) the call is a
        // no-op when safeMode is already enabled, and throws if one tries to
        // disable it — i.e. it can only ever reinforce the mode set above.
        ParserConfig.getGlobalInstance().setSafeMode(true);
    }
}

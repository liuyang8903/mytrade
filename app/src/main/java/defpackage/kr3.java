package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class kr3 extends IOException {
    public kr3(String str) {
        super(str);
    }

    static jr3 a() {
        return new jr3("Protocol message tag had invalid wire type.");
    }

    static kr3 b() {
        return new kr3("Protocol message contained an invalid tag (zero).");
    }

    static kr3 c() {
        return new kr3("Protocol message had invalid UTF-8.");
    }

    static kr3 d() {
        return new kr3("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static kr3 e() {
        return new kr3("Failed to parse the message.");
    }

    static kr3 f() {
        return new kr3("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}

package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class n74 extends IOException {
    public n74(String str) {
        super(str);
    }

    static m74 a() {
        return new m74("Protocol message tag had invalid wire type.");
    }

    static n74 b() {
        return new n74("Protocol message contained an invalid tag (zero).");
    }

    static n74 c() {
        return new n74("Protocol message had invalid UTF-8.");
    }

    static n74 d() {
        return new n74("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static n74 e() {
        return new n74("Failed to parse the message.");
    }

    static n74 f() {
        return new n74("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}

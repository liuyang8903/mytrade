package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class p61 extends IOException {
    private dk1 m;
    private boolean n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends p61 {
        public a(String str) {
            super(str);
        }
    }

    public p61(String str) {
        super(str);
        this.m = null;
    }

    static p61 b() {
        return new p61("Protocol message end-group tag did not match expected tag.");
    }

    static p61 c() {
        return new p61("Protocol message contained an invalid tag (zero).");
    }

    static p61 d() {
        return new p61("Protocol message had invalid UTF-8.");
    }

    static a e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    static p61 f() {
        return new p61("CodedInputStream encountered a malformed varint.");
    }

    static p61 g() {
        return new p61("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static p61 h() {
        return new p61("Failed to parse the message.");
    }

    static p61 i() {
        return new p61("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    static p61 l() {
        return new p61("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static p61 m() {
        return new p61("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    boolean a() {
        return this.n;
    }

    void j() {
        this.n = true;
    }

    public p61 k(dk1 dk1Var) {
        this.m = dk1Var;
        return this;
    }

    public p61(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.m = null;
    }
}

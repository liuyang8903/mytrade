package okio;

import defpackage.f51;
import defpackage.k61;
import defpackage.nm0;
import defpackage.nv0;
import java.io.Closeable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes2.dex */
final /* synthetic */ class Okio__OkioKt {
    public static final Sink blackhole() {
        return new BlackholeSink();
    }

    public static final BufferedSource buffer(Source source) {
        k61.e(source, "<this>");
        return new RealBufferedSource(source);
    }

    public static final <T extends Closeable, R> R use(T t, nv0 nv0Var) {
        R r;
        k61.e(nv0Var, "block");
        Throwable th = null;
        try {
            r = (R) nv0Var.invoke(t);
            f51.b(1);
            if (t != null) {
                try {
                    t.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            f51.a(1);
        } catch (Throwable th3) {
            f51.b(1);
            if (t != null) {
                try {
                    t.close();
                } catch (Throwable th4) {
                    nm0.a(th3, th4);
                }
            }
            f51.a(1);
            th = th3;
            r = null;
        }
        if (th != null) {
            throw th;
        }
        k61.b(r);
        return r;
    }

    public static final BufferedSink buffer(Sink sink) {
        k61.e(sink, "<this>");
        return new RealBufferedSink(sink);
    }
}

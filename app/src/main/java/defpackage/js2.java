package defpackage;

import android.content.Context;
import java.io.Closeable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class js2 implements Closeable {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface a {
        a a(Context context);

        js2 build();
    }

    js2() {
    }

    abstract rj0 a();

    abstract is2 b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }
}

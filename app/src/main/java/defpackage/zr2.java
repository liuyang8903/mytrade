package defpackage;

import android.util.Base64;
import defpackage.db;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class zr2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a {
        public abstract zr2 a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(ax1 ax1Var);
    }

    public static a a() {
        return new db.b().d(ax1.DEFAULT);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract ax1 d();

    public boolean e() {
        return c() != null;
    }

    public zr2 f(ax1 ax1Var) {
        return a().b(b()).d(ax1Var).c(c()).a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : Base64.encodeToString(c(), 2));
    }
}

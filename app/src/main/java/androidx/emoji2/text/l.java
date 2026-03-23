package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import defpackage.mf1;
import defpackage.ow1;
import defpackage.xq2;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class l {
    private final mf1 a;
    private final char[] b;
    private final a c = new a(1024);
    private final Typeface d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        private final SparseArray a;
        private m b;

        private a() {
            this(1);
        }

        a a(int i) {
            SparseArray sparseArray = this.a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i);
        }

        final m b() {
            return this.b;
        }

        void c(m mVar, int i, int i2) {
            a a = a(mVar.b(i));
            if (a == null) {
                a = new a();
                this.a.put(mVar.b(i), a);
            }
            if (i2 > i) {
                a.c(mVar, i + 1, i2);
            } else {
                a.b = mVar;
            }
        }

        a(int i) {
            this.a = new SparseArray(i);
        }
    }

    private l(Typeface typeface, mf1 mf1Var) {
        this.d = typeface;
        this.a = mf1Var;
        this.b = new char[mf1Var.k() * 2];
        a(mf1Var);
    }

    private void a(mf1 mf1Var) {
        int k = mf1Var.k();
        for (int i = 0; i < k; i++) {
            m mVar = new m(this, i);
            Character.toChars(mVar.f(), this.b, i * 2);
            h(mVar);
        }
    }

    public static l b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            xq2.a("EmojiCompat.MetadataRepo.create");
            return new l(typeface, k.b(byteBuffer));
        } finally {
            xq2.b();
        }
    }

    public char[] c() {
        return this.b;
    }

    public mf1 d() {
        return this.a;
    }

    int e() {
        return this.a.l();
    }

    a f() {
        return this.c;
    }

    Typeface g() {
        return this.d;
    }

    void h(m mVar) {
        ow1.h(mVar, "emoji metadata cannot be null");
        ow1.b(mVar.c() > 0, "invalid metadata codepoint length");
        this.c.c(mVar, 0, mVar.c() - 1);
    }
}

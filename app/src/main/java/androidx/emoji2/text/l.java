package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import defpackage.b52;
import defpackage.j33;
import defpackage.kl1;
import java.nio.ByteBuffer;
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class l {
    private final kl1 a;
    private final char[] b;
    private final a c = new a(Segment.SHARE_MINIMUM);
    private final Typeface d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    private l(Typeface typeface, kl1 kl1Var) {
        this.d = typeface;
        this.a = kl1Var;
        this.b = new char[kl1Var.k() * 2];
        a(kl1Var);
    }

    private void a(kl1 kl1Var) {
        int k = kl1Var.k();
        for (int i = 0; i < k; i++) {
            m mVar = new m(this, i);
            Character.toChars(mVar.f(), this.b, i * 2);
            h(mVar);
        }
    }

    public static l b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            j33.a("EmojiCompat.MetadataRepo.create");
            return new l(typeface, k.b(byteBuffer));
        } finally {
            j33.b();
        }
    }

    public char[] c() {
        return this.b;
    }

    public kl1 d() {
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
        b52.h(mVar, "emoji metadata cannot be null");
        b52.b(mVar.c() > 0, "invalid metadata codepoint length");
        this.c.c(mVar, 0, mVar.c() - 1);
    }
}

package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class pa extends ia0 {
    private final Context a;
    private final i10 b;
    private final i10 c;
    private final String d;

    pa(Context context, i10 i10Var, i10 i10Var2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.a = context;
        if (i10Var == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.b = i10Var;
        if (i10Var2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.c = i10Var2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    @Override // defpackage.ia0
    public Context b() {
        return this.a;
    }

    @Override // defpackage.ia0
    public String c() {
        return this.d;
    }

    @Override // defpackage.ia0
    public i10 d() {
        return this.c;
    }

    @Override // defpackage.ia0
    public i10 e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ia0) {
            ia0 ia0Var = (ia0) obj;
            if (this.a.equals(ia0Var.b()) && this.b.equals(ia0Var.e()) && this.c.equals(ia0Var.d()) && this.d.equals(ia0Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.a + ", wallClock=" + this.b + ", monotonicClock=" + this.c + ", backendName=" + this.d + "}";
    }
}

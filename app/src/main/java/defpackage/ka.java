package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ka extends w80 {
    private final Context a;
    private final p00 b;
    private final p00 c;
    private final String d;

    ka(Context context, p00 p00Var, p00 p00Var2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.a = context;
        if (p00Var == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.b = p00Var;
        if (p00Var2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.c = p00Var2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    @Override // defpackage.w80
    public Context b() {
        return this.a;
    }

    @Override // defpackage.w80
    public String c() {
        return this.d;
    }

    @Override // defpackage.w80
    public p00 d() {
        return this.c;
    }

    @Override // defpackage.w80
    public p00 e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w80) {
            w80 w80Var = (w80) obj;
            if (this.a.equals(w80Var.b()) && this.b.equals(w80Var.e()) && this.c.equals(w80Var.d()) && this.d.equals(w80Var.c())) {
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

package defpackage;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class qh {
    private final String a;
    private final List b;
    private final int c;
    private final String d;
    private final String e;
    private final int f;
    public boolean g;
    private final qh h;

    public qh(String str, List list, int i, String str2, String str3, int i2, boolean z, qh qhVar) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = str2;
        this.e = str3;
        this.f = i2;
        this.g = z;
        this.h = qhVar;
    }

    public List a() {
        return this.b;
    }

    public int b() {
        return this.f;
    }

    public int c() {
        return this.c;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            qh qhVar = (qh) obj;
            if (this.c == qhVar.c && this.f == qhVar.f && this.g == qhVar.g && Objects.equals(this.a, qhVar.a) && Objects.equals(this.b, qhVar.b) && Objects.equals(this.d, qhVar.d) && Objects.equals(this.e, qhVar.e) && Objects.equals(this.h, qhVar.h)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.a;
    }

    public qh g() {
        return this.h;
    }

    public boolean h() {
        return this.g;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), this.d, this.e, Integer.valueOf(this.f), Boolean.valueOf(this.g), this.h);
    }
}

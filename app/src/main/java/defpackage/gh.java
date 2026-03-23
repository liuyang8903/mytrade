package defpackage;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gh {
    private final String a;
    private final List b;
    private final int c;
    private final String d;
    private final String e;
    private final int f;
    public boolean g;
    private final gh h;

    public gh(String str, List list, int i, String str2, String str3, int i2, boolean z, gh ghVar) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = str2;
        this.e = str3;
        this.f = i2;
        this.g = z;
        this.h = ghVar;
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
            gh ghVar = (gh) obj;
            if (this.c == ghVar.c && this.f == ghVar.f && this.g == ghVar.g && Objects.equals(this.a, ghVar.a) && Objects.equals(this.b, ghVar.b) && Objects.equals(this.d, ghVar.d) && Objects.equals(this.e, ghVar.e) && Objects.equals(this.h, ghVar.h)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.a;
    }

    public gh g() {
        return this.h;
    }

    public boolean h() {
        return this.g;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), this.d, this.e, Integer.valueOf(this.f), Boolean.valueOf(this.g), this.h);
    }
}

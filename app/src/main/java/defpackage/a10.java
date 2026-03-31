package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a10 {
    private final String a;
    private List b;
    private final List c;
    private final Set d;
    private final List e;
    private final List f;
    private final List g;

    public a10(String str) {
        k61.e(str, "serialName");
        this.a = str;
        this.b = j20.j();
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    public static /* synthetic */ void b(a10 a10Var, String str, gn2 gn2Var, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            list = j20.j();
        }
        if ((i & 8) != 0) {
            z = false;
        }
        a10Var.a(str, gn2Var, list, z);
    }

    public final void a(String str, gn2 gn2Var, List list, boolean z) {
        k61.e(str, "elementName");
        k61.e(gn2Var, "descriptor");
        k61.e(list, "annotations");
        if (this.d.add(str)) {
            this.c.add(str);
            this.e.add(gn2Var);
            this.f.add(list);
            this.g.add(Boolean.valueOf(z));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + str + "' is already registered in " + this.a).toString());
    }

    public final List c() {
        return this.b;
    }

    public final List d() {
        return this.f;
    }

    public final List e() {
        return this.e;
    }

    public final List f() {
        return this.c;
    }

    public final List g() {
        return this.g;
    }

    public final void h(List list) {
        k61.e(list, "<set-?>");
        this.b = list;
    }
}

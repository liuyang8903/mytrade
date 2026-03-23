package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class tc0 implements nc0 {
    c03 d;
    int f;
    public int g;
    public nc0 a = null;
    public boolean b = false;
    public boolean c = false;
    a e = a.UNKNOWN;
    int h = 1;
    pd0 i = null;
    public boolean j = false;
    List k = new ArrayList();
    List l = new ArrayList();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public tc0(c03 c03Var) {
        this.d = c03Var;
    }

    @Override // defpackage.nc0
    public void a(nc0 nc0Var) {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            if (!((tc0) it.next()).j) {
                return;
            }
        }
        this.c = true;
        nc0 nc0Var2 = this.a;
        if (nc0Var2 != null) {
            nc0Var2.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        tc0 tc0Var = null;
        int i = 0;
        for (tc0 tc0Var2 : this.l) {
            if (!(tc0Var2 instanceof pd0)) {
                i++;
                tc0Var = tc0Var2;
            }
        }
        if (tc0Var != null && i == 1 && tc0Var.j) {
            pd0 pd0Var = this.i;
            if (pd0Var != null) {
                if (!pd0Var.j) {
                    return;
                } else {
                    this.f = this.h * pd0Var.g;
                }
            }
            d(tc0Var.g + this.f);
        }
        nc0 nc0Var3 = this.a;
        if (nc0Var3 != null) {
            nc0Var3.a(this);
        }
    }

    public void b(nc0 nc0Var) {
        this.k.add(nc0Var);
        if (this.j) {
            nc0Var.a(nc0Var);
        }
    }

    public void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (nc0 nc0Var : this.k) {
            nc0Var.a(nc0Var);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.s());
        sb.append(":");
        sb.append(this.e);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}

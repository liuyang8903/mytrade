package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class te0 implements je0 {
    zd3 d;
    int f;
    public int g;
    public je0 a = null;
    public boolean b = false;
    public boolean c = false;
    a e = a.UNKNOWN;
    int h = 1;
    rf0 i = null;
    public boolean j = false;
    List k = new ArrayList();
    List l = new ArrayList();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    public te0(zd3 zd3Var) {
        this.d = zd3Var;
    }

    @Override // defpackage.je0
    public void a(je0 je0Var) {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            if (!((te0) it.next()).j) {
                return;
            }
        }
        this.c = true;
        je0 je0Var2 = this.a;
        if (je0Var2 != null) {
            je0Var2.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        te0 te0Var = null;
        int i = 0;
        for (te0 te0Var2 : this.l) {
            if (!(te0Var2 instanceof rf0)) {
                i++;
                te0Var = te0Var2;
            }
        }
        if (te0Var != null && i == 1 && te0Var.j) {
            rf0 rf0Var = this.i;
            if (rf0Var != null) {
                if (!rf0Var.j) {
                    return;
                } else {
                    this.f = this.h * rf0Var.g;
                }
            }
            d(te0Var.g + this.f);
        }
        je0 je0Var3 = this.a;
        if (je0Var3 != null) {
            je0Var3.a(this);
        }
    }

    public void b(je0 je0Var) {
        this.k.add(je0Var);
        if (this.j) {
            je0Var.a(je0Var);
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
        for (je0 je0Var : this.k) {
            je0Var.a(je0Var);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.u());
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

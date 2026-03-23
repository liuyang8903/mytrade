package defpackage;

import defpackage.pg2;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class h50 {
    public final o50 b;
    public final b c;
    public h50 d;
    pg2 g;
    private HashSet a = null;
    public int e = 0;
    int f = -1;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public h50(o50 o50Var, b bVar) {
        this.b = o50Var;
        this.c = bVar;
    }

    public boolean a(h50 h50Var, int i) {
        return b(h50Var, i, -1, false);
    }

    public boolean b(h50 h50Var, int i, int i2, boolean z) {
        if (h50Var == null) {
            l();
            return true;
        }
        if (!z && !k(h50Var)) {
            return false;
        }
        this.d = h50Var;
        if (h50Var.a == null) {
            h50Var.a = new HashSet();
        }
        this.d.a.add(this);
        if (i > 0) {
            this.e = i;
        } else {
            this.e = 0;
        }
        this.f = i2;
        return true;
    }

    public int c() {
        h50 h50Var;
        if (this.b.P() == 8) {
            return 0;
        }
        return (this.f <= -1 || (h50Var = this.d) == null || h50Var.b.P() != 8) ? this.e : this.f;
    }

    public final h50 d() {
        switch (a.a[this.c.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.b.F;
            case 3:
                return this.b.D;
            case 4:
                return this.b.G;
            case 5:
                return this.b.E;
            default:
                throw new AssertionError(this.c.name());
        }
    }

    public o50 e() {
        return this.b;
    }

    public pg2 f() {
        return this.g;
    }

    public h50 g() {
        return this.d;
    }

    public b h() {
        return this.c;
    }

    public boolean i() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((h50) it.next()).d().j()) {
                return true;
            }
        }
        return false;
    }

    public boolean j() {
        return this.d != null;
    }

    public boolean k(h50 h50Var) {
        if (h50Var == null) {
            return false;
        }
        b h = h50Var.h();
        b bVar = this.c;
        if (h == bVar) {
            return bVar != b.BASELINE || (h50Var.e().T() && e().T());
        }
        switch (a.a[bVar.ordinal()]) {
            case 1:
                return (h == b.BASELINE || h == b.CENTER_X || h == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = h == b.LEFT || h == b.RIGHT;
                return h50Var.e() instanceof mu0 ? z || h == b.CENTER_X : z;
            case 4:
            case 5:
                boolean z2 = h == b.TOP || h == b.BOTTOM;
                return h50Var.e() instanceof mu0 ? z2 || h == b.CENTER_Y : z2;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.c.name());
        }
    }

    public void l() {
        HashSet hashSet;
        h50 h50Var = this.d;
        if (h50Var != null && (hashSet = h50Var.a) != null) {
            hashSet.remove(this);
        }
        this.d = null;
        this.e = 0;
        this.f = -1;
    }

    public void m(ai aiVar) {
        pg2 pg2Var = this.g;
        if (pg2Var == null) {
            this.g = new pg2(pg2.a.UNRESTRICTED, null);
        } else {
            pg2Var.d();
        }
    }

    public void n(int i) {
        if (j()) {
            this.f = i;
        }
    }

    public String toString() {
        return this.b.s() + ":" + this.c.toString();
    }
}

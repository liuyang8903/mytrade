package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class jj extends c03 {
    ArrayList k;
    private int l;

    public jj(o50 o50Var, int i) {
        super(o50Var);
        this.k = new ArrayList();
        this.f = i;
        q();
    }

    private void q() {
        o50 o50Var;
        o50 o50Var2 = this.b;
        o50 I = o50Var2.I(this.f);
        while (true) {
            o50 o50Var3 = I;
            o50Var = o50Var2;
            o50Var2 = o50Var3;
            if (o50Var2 == null) {
                break;
            } else {
                I = o50Var2.I(this.f);
            }
        }
        this.b = o50Var;
        this.k.add(o50Var.K(this.f));
        o50 G = o50Var.G(this.f);
        while (G != null) {
            this.k.add(G.K(this.f));
            G = G.G(this.f);
        }
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c03 c03Var = (c03) obj;
            int i2 = this.f;
            if (i2 == 0) {
                c03Var.b.c = this;
            } else if (i2 == 1) {
                c03Var.b.d = this;
            }
        }
        if (this.f == 0 && ((p50) this.b.H()).c1() && this.k.size() > 1) {
            ArrayList arrayList2 = this.k;
            this.b = ((c03) arrayList2.get(arrayList2.size() - 1)).b;
        }
        this.l = this.f == 0 ? this.b.y() : this.b.M();
    }

    private o50 r() {
        for (int i = 0; i < this.k.size(); i++) {
            c03 c03Var = (c03) this.k.get(i);
            if (c03Var.b.P() != 8) {
                return c03Var.b;
            }
        }
        return null;
    }

    private o50 s() {
        for (int size = this.k.size() - 1; size >= 0; size--) {
            c03 c03Var = (c03) this.k.get(size);
            if (c03Var.b.P() != 8) {
                return c03Var.b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x01b9, code lost:
    
        if (r2 != r7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01e5, code lost:
    
        r12 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01e1, code lost:
    
        r12 = r25 + 1;
        r7 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01df, code lost:
    
        if (r2 != r7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0416, code lost:
    
        r1 = r1 - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00d6, code lost:
    
        if (r2.j != false) goto L58;
     */
    @Override // defpackage.c03, defpackage.nc0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(defpackage.nc0 r27) {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj.a(nc0):void");
    }

    @Override // defpackage.c03
    void d() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((c03) obj).d();
        }
        int size2 = this.k.size();
        if (size2 < 1) {
            return;
        }
        o50 o50Var = ((c03) this.k.get(0)).b;
        o50 o50Var2 = ((c03) this.k.get(size2 - 1)).b;
        if (this.f == 0) {
            h50 h50Var = o50Var.D;
            h50 h50Var2 = o50Var2.F;
            tc0 i2 = i(h50Var, 0);
            int c = h50Var.c();
            o50 r = r();
            if (r != null) {
                c = r.D.c();
            }
            if (i2 != null) {
                b(this.h, i2, c);
            }
            tc0 i3 = i(h50Var2, 0);
            int c2 = h50Var2.c();
            o50 s = s();
            if (s != null) {
                c2 = s.F.c();
            }
            if (i3 != null) {
                b(this.i, i3, -c2);
            }
        } else {
            h50 h50Var3 = o50Var.E;
            h50 h50Var4 = o50Var2.G;
            tc0 i4 = i(h50Var3, 1);
            int c3 = h50Var3.c();
            o50 r2 = r();
            if (r2 != null) {
                c3 = r2.E.c();
            }
            if (i4 != null) {
                b(this.h, i4, c3);
            }
            tc0 i5 = i(h50Var4, 1);
            int c4 = h50Var4.c();
            o50 s2 = s();
            if (s2 != null) {
                c4 = s2.G.c();
            }
            if (i5 != null) {
                b(this.i, i5, -c4);
            }
        }
        this.h.a = this;
        this.i.a = this;
    }

    @Override // defpackage.c03
    public void e() {
        for (int i = 0; i < this.k.size(); i++) {
            ((c03) this.k.get(i)).e();
        }
    }

    @Override // defpackage.c03
    void f() {
        this.c = null;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((c03) obj).f();
        }
    }

    @Override // defpackage.c03
    public long j() {
        int size = this.k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = j + r4.h.f + ((c03) this.k.get(i)).j() + r4.i.f;
        }
        return j;
    }

    @Override // defpackage.c03
    boolean m() {
        int size = this.k.size();
        for (int i = 0; i < size; i++) {
            if (!((c03) this.k.get(i)).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        String sb2 = sb.toString();
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb2 = ((sb2 + "<") + ((c03) obj)) + "> ";
        }
        return sb2;
    }
}

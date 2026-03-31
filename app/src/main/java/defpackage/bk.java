package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class bk extends zd3 {
    ArrayList k;
    private int l;

    public bk(v60 v60Var, int i) {
        super(v60Var);
        this.k = new ArrayList();
        this.f = i;
        q();
    }

    private void q() {
        v60 v60Var;
        v60 v60Var2 = this.b;
        v60 M = v60Var2.M(this.f);
        while (true) {
            v60 v60Var3 = M;
            v60Var = v60Var2;
            v60Var2 = v60Var3;
            if (v60Var2 == null) {
                break;
            } else {
                M = v60Var2.M(this.f);
            }
        }
        this.b = v60Var;
        this.k.add(v60Var.O(this.f));
        v60 K = v60Var.K(this.f);
        while (K != null) {
            this.k.add(K.O(this.f));
            K = K.K(this.f);
        }
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zd3 zd3Var = (zd3) obj;
            int i2 = this.f;
            if (i2 == 0) {
                zd3Var.b.c = this;
            } else if (i2 == 1) {
                zd3Var.b.d = this;
            }
        }
        if (this.f == 0 && ((w60) this.b.L()).K1() && this.k.size() > 1) {
            ArrayList arrayList2 = this.k;
            this.b = ((zd3) arrayList2.get(arrayList2.size() - 1)).b;
        }
        this.l = this.f == 0 ? this.b.A() : this.b.Q();
    }

    private v60 r() {
        for (int i = 0; i < this.k.size(); i++) {
            zd3 zd3Var = (zd3) this.k.get(i);
            if (zd3Var.b.T() != 8) {
                return zd3Var.b;
            }
        }
        return null;
    }

    private v60 s() {
        for (int size = this.k.size() - 1; size >= 0; size--) {
            zd3 zd3Var = (zd3) this.k.get(size);
            if (zd3Var.b.T() != 8) {
                return zd3Var.b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:290:0x03f6, code lost:
    
        r1 = r1 - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d4, code lost:
    
        if (r3.j != false) goto L56;
     */
    @Override // defpackage.zd3, defpackage.je0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(defpackage.je0 r27) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk.a(je0):void");
    }

    @Override // defpackage.zd3
    void d() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zd3) obj).d();
        }
        int size2 = this.k.size();
        if (size2 < 1) {
            return;
        }
        v60 v60Var = ((zd3) this.k.get(0)).b;
        v60 v60Var2 = ((zd3) this.k.get(size2 - 1)).b;
        if (this.f == 0) {
            o60 o60Var = v60Var.P;
            o60 o60Var2 = v60Var2.R;
            te0 i2 = i(o60Var, 0);
            int f = o60Var.f();
            v60 r = r();
            if (r != null) {
                f = r.P.f();
            }
            if (i2 != null) {
                b(this.h, i2, f);
            }
            te0 i3 = i(o60Var2, 0);
            int f2 = o60Var2.f();
            v60 s = s();
            if (s != null) {
                f2 = s.R.f();
            }
            if (i3 != null) {
                b(this.i, i3, -f2);
            }
        } else {
            o60 o60Var3 = v60Var.Q;
            o60 o60Var4 = v60Var2.S;
            te0 i4 = i(o60Var3, 1);
            int f3 = o60Var3.f();
            v60 r2 = r();
            if (r2 != null) {
                f3 = r2.Q.f();
            }
            if (i4 != null) {
                b(this.h, i4, f3);
            }
            te0 i5 = i(o60Var4, 1);
            int f4 = o60Var4.f();
            v60 s2 = s();
            if (s2 != null) {
                f4 = s2.S.f();
            }
            if (i5 != null) {
                b(this.i, i5, -f4);
            }
        }
        this.h.a = this;
        this.i.a = this;
    }

    @Override // defpackage.zd3
    public void e() {
        for (int i = 0; i < this.k.size(); i++) {
            ((zd3) this.k.get(i)).e();
        }
    }

    @Override // defpackage.zd3
    void f() {
        this.c = null;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zd3) obj).f();
        }
    }

    @Override // defpackage.zd3
    public long j() {
        int size = this.k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = j + r4.h.f + ((zd3) this.k.get(i)).j() + r4.i.f;
        }
        return j;
    }

    @Override // defpackage.zd3
    boolean m() {
        int size = this.k.size();
        for (int i = 0; i < size; i++) {
            if (!((zd3) this.k.get(i)).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append("<");
            sb.append((zd3) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}

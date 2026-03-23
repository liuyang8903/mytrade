package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class zq3 extends gp3 {
    private final br3 m;
    protected br3 n;
    protected boolean o = false;

    protected zq3(br3 br3Var) {
        this.m = br3Var;
        this.n = (br3) br3Var.y(4, null, null);
    }

    private static final void m(br3 br3Var, br3 br3Var2) {
        us3.a().b(br3Var.getClass()).f(br3Var, br3Var2);
    }

    @Override // defpackage.ns3
    public final /* synthetic */ ms3 b() {
        return this.m;
    }

    @Override // defpackage.gp3
    protected final /* synthetic */ gp3 j(hp3 hp3Var) {
        o((br3) hp3Var);
        return this;
    }

    @Override // defpackage.gp3
    public final /* bridge */ /* synthetic */ gp3 k(byte[] bArr, int i, int i2) {
        p(bArr, 0, i2, nq3.c);
        return this;
    }

    @Override // defpackage.gp3
    public final /* bridge */ /* synthetic */ gp3 l(byte[] bArr, int i, int i2, nq3 nq3Var) {
        p(bArr, 0, i2, nq3Var);
        return this;
    }

    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final zq3 clone() {
        zq3 zq3Var = (zq3) this.m.y(5, null, null);
        zq3Var.o(i());
        return zq3Var;
    }

    public final zq3 o(br3 br3Var) {
        if (this.o) {
            s();
            this.o = false;
        }
        m(this.n, br3Var);
        return this;
    }

    public final zq3 p(byte[] bArr, int i, int i2, nq3 nq3Var) {
        if (this.o) {
            s();
            this.o = false;
        }
        try {
            us3.a().b(this.n.getClass()).h(this.n, bArr, 0, i2, new kp3(nq3Var));
            return this;
        } catch (kr3 e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw kr3.f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002e, code lost:
    
        if (r3 != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.br3 q() {
        /*
            r5 = this;
            br3 r0 = r5.i()
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r0.y(r1, r2, r2)
            java.lang.Byte r3 = (java.lang.Byte) r3
            byte r3 = r3.byteValue()
            if (r3 != r1) goto L13
            goto L30
        L13:
            if (r3 == 0) goto L31
            us3 r3 = defpackage.us3.a()
            java.lang.Class r4 = r0.getClass()
            xs3 r3 = r3.b(r4)
            boolean r3 = r3.c(r0)
            if (r1 == r3) goto L29
            r1 = r2
            goto L2a
        L29:
            r1 = r0
        L2a:
            r4 = 2
            r0.y(r4, r1, r2)
            if (r3 == 0) goto L31
        L30:
            return r0
        L31:
            ft3 r1 = new ft3
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq3.q():br3");
    }

    @Override // defpackage.ls3
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public br3 i() {
        if (this.o) {
            return this.n;
        }
        br3 br3Var = this.n;
        us3.a().b(br3Var.getClass()).a(br3Var);
        this.o = true;
        return this.n;
    }

    protected void s() {
        br3 br3Var = (br3) this.n.y(4, null, null);
        m(br3Var, this.n);
        this.n = br3Var;
    }
}

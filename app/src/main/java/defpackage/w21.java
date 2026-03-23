package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class w21 extends k31 implements c30 {
    private final boolean o;

    public w21(t21 t21Var) {
        super(true);
        q0(t21Var);
        this.o = T0();
    }

    private final boolean T0() {
        k31 A;
        vz m0 = m0();
        wz wzVar = m0 instanceof wz ? (wz) m0 : null;
        if (wzVar != null && (A = wzVar.A()) != null) {
            while (!A.j0()) {
                vz m02 = A.m0();
                wz wzVar2 = m02 instanceof wz ? (wz) m02 : null;
                if (wzVar2 != null && (A = wzVar2.A()) != null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.k31
    public boolean j0() {
        return this.o;
    }

    @Override // defpackage.k31
    public boolean k0() {
        return true;
    }
}

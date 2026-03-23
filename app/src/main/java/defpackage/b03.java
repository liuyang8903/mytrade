package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class b03 extends o50 {
    public ArrayList G0 = new ArrayList();

    public ArrayList L0() {
        return this.G0;
    }

    public abstract void M0();

    public void N0(o50 o50Var) {
        this.G0.remove(o50Var);
        o50Var.x0(null);
    }

    public void O0() {
        this.G0.clear();
    }

    @Override // defpackage.o50
    public void Z() {
        this.G0.clear();
        super.Z();
    }

    public void a(o50 o50Var) {
        this.G0.add(o50Var);
        if (o50Var.H() != null) {
            ((b03) o50Var.H()).N0(o50Var);
        }
        o50Var.x0(this);
    }

    @Override // defpackage.o50
    public void b0(ai aiVar) {
        super.b0(aiVar);
        int size = this.G0.size();
        for (int i = 0; i < size; i++) {
            ((o50) this.G0.get(i)).b0(aiVar);
        }
    }
}

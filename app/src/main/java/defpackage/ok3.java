package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ok3 extends zq3 implements ns3 {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    /* synthetic */ ok3(defpackage.ck3 r1) {
        /*
            r0 = this;
            pk3 r1 = defpackage.pk3.E()
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok3.<init>(ck3):void");
    }

    public final int t() {
        return ((pk3) this.n).A();
    }

    public final nk3 u(int i) {
        return ((pk3) this.n).C(i);
    }

    public final ok3 v() {
        if (this.o) {
            s();
            this.o = false;
        }
        ((pk3) this.n).zzk = br3.q();
        return this;
    }

    public final ok3 w(int i, mk3 mk3Var) {
        if (this.o) {
            s();
            this.o = false;
        }
        pk3.M((pk3) this.n, i, (nk3) mk3Var.q());
        return this;
    }

    public final String x() {
        return ((pk3) this.n).H();
    }

    public final List y() {
        return Collections.unmodifiableList(((pk3) this.n).I());
    }

    public final List z() {
        return Collections.unmodifiableList(((pk3) this.n).J());
    }
}

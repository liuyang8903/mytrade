package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class s04 extends c74 implements q84 {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    /* synthetic */ s04(defpackage.g04 r1) {
        /*
            r0 = this;
            t04 r1 = defpackage.t04.E()
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s04.<init>(g04):void");
    }

    public final List A() {
        return Collections.unmodifiableList(((t04) this.n).J());
    }

    public final int u() {
        return ((t04) this.n).A();
    }

    public final r04 v(int i) {
        return ((t04) this.n).C(i);
    }

    public final s04 w() {
        if (this.o) {
            t();
            this.o = false;
        }
        ((t04) this.n).zzk = e74.q();
        return this;
    }

    public final s04 x(int i, q04 q04Var) {
        if (this.o) {
            t();
            this.o = false;
        }
        t04.M((t04) this.n, i, (r04) q04Var.r());
        return this;
    }

    public final String y() {
        return ((t04) this.n).H();
    }

    public final List z() {
        return Collections.unmodifiableList(((t04) this.n).I());
    }
}

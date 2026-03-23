package defpackage;

import com.google.android.gms.common.Feature;
import defpackage.cn2;
import defpackage.u5;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class h73 extends cn2 {
    final /* synthetic */ cn2.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h73(cn2.a aVar, Feature[] featureArr, boolean z, int i) {
        super(featureArr, z, i);
        this.d = aVar;
    }

    @Override // defpackage.cn2
    protected final void b(u5.b bVar, dn2 dn2Var) {
        a42 a42Var;
        a42Var = this.d.a;
        a42Var.accept(bVar, dn2Var);
    }
}

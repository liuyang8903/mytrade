package defpackage;

import com.google.android.gms.common.Feature;
import defpackage.hz2;
import defpackage.v5;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ln3 extends hz2 {
    final /* synthetic */ hz2.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ln3(hz2.a aVar, Feature[] featureArr, boolean z, int i) {
        super(featureArr, z, i);
        this.d = aVar;
    }

    @Override // defpackage.hz2
    protected final void b(v5.b bVar, iz2 iz2Var) {
        td2 td2Var;
        td2Var = this.d.a;
        td2Var.accept(bVar, iz2Var);
    }
}

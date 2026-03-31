package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.c;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ov3 extends c {
    private final Bundle I;

    public ov3(Context context, Looper looper, f10 f10Var, k9 k9Var, z50 z50Var, ly1 ly1Var) {
        super(context, looper, 16, f10Var, z50Var, ly1Var);
        this.I = new Bundle();
    }

    @Override // com.google.android.gms.common.internal.b
    protected final String D() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // com.google.android.gms.common.internal.b
    protected final String E() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // com.google.android.gms.common.internal.b
    public final boolean R() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.b, v5.f
    public final int k() {
        return d.a;
    }

    @Override // com.google.android.gms.common.internal.b, v5.f
    public final boolean n() {
        f10 i0 = i0();
        return (TextUtils.isEmpty(i0.b()) || i0.e(j9.a).isEmpty()) ? false : true;
    }

    @Override // com.google.android.gms.common.internal.b
    protected final /* synthetic */ IInterface r(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return queryLocalInterface instanceof vv3 ? (vv3) queryLocalInterface : new vv3(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    protected final Bundle z() {
        return this.I;
    }
}

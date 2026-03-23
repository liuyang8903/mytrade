package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.c;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class kf3 extends c {
    private final Bundle I;

    public kf3(Context context, Looper looper, m00 m00Var, n9 n9Var, b50 b50Var, kq1 kq1Var) {
        super(context, looper, 16, m00Var, b50Var, kq1Var);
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

    @Override // com.google.android.gms.common.internal.b
    public final int k() {
        return d.a;
    }

    @Override // com.google.android.gms.common.internal.b, u5.f
    public final boolean n() {
        m00 i0 = i0();
        return (TextUtils.isEmpty(i0.b()) || i0.e(m9.a).isEmpty()) ? false : true;
    }

    @Override // com.google.android.gms.common.internal.b
    protected final /* synthetic */ IInterface r(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return queryLocalInterface instanceof rf3 ? (rf3) queryLocalInterface : new rf3(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    protected final Bundle z() {
        return this.I;
    }
}

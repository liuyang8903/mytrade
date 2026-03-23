package defpackage;

import android.os.Parcel;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ja3 extends d93 implements ka3 {
    public ja3() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // defpackage.d93
    protected final boolean e(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            k();
        } else {
            if (i != 2) {
                return false;
            }
            v();
        }
        return true;
    }
}

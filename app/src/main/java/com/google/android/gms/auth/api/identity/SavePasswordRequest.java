package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public class SavePasswordRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SavePasswordRequest> CREATOR = new l();
    private final SignInPassword m;
    private final String n;
    private final int o;

    SavePasswordRequest(SignInPassword signInPassword, String str, int i) {
        this.m = (SignInPassword) x42.l(signInPassword);
        this.n = str;
        this.o = i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SavePasswordRequest)) {
            return false;
        }
        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) obj;
        return rx1.a(this.m, savePasswordRequest.m) && rx1.a(this.n, savePasswordRequest.n) && this.o == savePasswordRequest.o;
    }

    public int hashCode() {
        return rx1.b(this.m, this.n);
    }

    public SignInPassword m0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.r(parcel, 1, m0(), i, false);
        pi2.t(parcel, 2, this.n, false);
        pi2.l(parcel, 3, this.o);
        pi2.b(parcel, a);
    }
}

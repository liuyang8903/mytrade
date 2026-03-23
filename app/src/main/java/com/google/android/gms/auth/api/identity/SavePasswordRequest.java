package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Deprecated
/* loaded from: classes.dex */
public class SavePasswordRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SavePasswordRequest> CREATOR = new l();
    private final SignInPassword m;
    private final String n;
    private final int o;

    SavePasswordRequest(SignInPassword signInPassword, String str, int i) {
        this.m = (SignInPassword) kw1.l(signInPassword);
        this.n = str;
        this.o = i;
    }

    public SignInPassword c0() {
        return this.m;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SavePasswordRequest)) {
            return false;
        }
        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) obj;
        return sp1.a(this.m, savePasswordRequest.m) && sp1.a(this.n, savePasswordRequest.n) && this.o == savePasswordRequest.o;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.r(parcel, 1, c0(), i, false);
        z72.t(parcel, 2, this.n, false);
        z72.l(parcel, 3, this.o);
        z72.b(parcel, a);
    }
}

package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement;
import defpackage.he3;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class AuthenticatorSelectionCriteria extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthenticatorSelectionCriteria> CREATOR = new s();
    private final Attachment m;
    private final Boolean n;
    private final zzay o;
    private final ResidentKeyRequirement p;

    AuthenticatorSelectionCriteria(String str, Boolean bool, String str2, String str3) {
        Attachment a;
        ResidentKeyRequirement residentKeyRequirement = null;
        if (str == null) {
            a = null;
        } else {
            try {
                a = Attachment.a(str);
            } catch (Attachment.a | ResidentKeyRequirement.a | he3 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.m = a;
        this.n = bool;
        this.o = str2 == null ? null : zzay.a(str2);
        if (str3 != null) {
            residentKeyRequirement = ResidentKeyRequirement.a(str3);
        }
        this.p = residentKeyRequirement;
    }

    public String c0() {
        Attachment attachment = this.m;
        if (attachment == null) {
            return null;
        }
        return attachment.toString();
    }

    public Boolean d0() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorSelectionCriteria)) {
            return false;
        }
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) obj;
        return sp1.a(this.m, authenticatorSelectionCriteria.m) && sp1.a(this.n, authenticatorSelectionCriteria.n) && sp1.a(this.o, authenticatorSelectionCriteria.o) && sp1.a(this.p, authenticatorSelectionCriteria.p);
    }

    public String g0() {
        ResidentKeyRequirement residentKeyRequirement = this.p;
        if (residentKeyRequirement == null) {
            return null;
        }
        return residentKeyRequirement.toString();
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.o, this.p);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 2, c0(), false);
        z72.d(parcel, 3, d0(), false);
        zzay zzayVar = this.o;
        z72.t(parcel, 4, zzayVar == null ? null : zzayVar.toString(), false);
        z72.t(parcel, 5, g0(), false);
        z72.b(parcel, a);
    }
}

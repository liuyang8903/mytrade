package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement;
import defpackage.lu3;
import defpackage.pi2;
import defpackage.rx1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AuthenticatorSelectionCriteria extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthenticatorSelectionCriteria> CREATOR = new s();
    private final Attachment m;
    private final Boolean n;
    private final zzay o;
    private final ResidentKeyRequirement p;

    AuthenticatorSelectionCriteria(String str, Boolean bool, String str2, String str3) {
        Attachment d;
        ResidentKeyRequirement residentKeyRequirement = null;
        if (str == null) {
            d = null;
        } else {
            try {
                d = Attachment.d(str);
            } catch (Attachment.a | ResidentKeyRequirement.a | lu3 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.m = d;
        this.n = bool;
        this.o = str2 == null ? null : zzay.d(str2);
        if (str3 != null) {
            residentKeyRequirement = ResidentKeyRequirement.d(str3);
        }
        this.p = residentKeyRequirement;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorSelectionCriteria)) {
            return false;
        }
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) obj;
        return rx1.a(this.m, authenticatorSelectionCriteria.m) && rx1.a(this.n, authenticatorSelectionCriteria.n) && rx1.a(this.o, authenticatorSelectionCriteria.o) && rx1.a(this.p, authenticatorSelectionCriteria.p);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.o, this.p);
    }

    public String m0() {
        Attachment attachment = this.m;
        if (attachment == null) {
            return null;
        }
        return attachment.toString();
    }

    public Boolean n0() {
        return this.n;
    }

    public String o0() {
        ResidentKeyRequirement residentKeyRequirement = this.p;
        if (residentKeyRequirement == null) {
            return null;
        }
        return residentKeyRequirement.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 2, m0(), false);
        pi2.d(parcel, 3, n0(), false);
        zzay zzayVar = this.o;
        pi2.t(parcel, 4, zzayVar == null ? null : zzayVar.toString(), false);
        pi2.t(parcel, 5, o0(), false);
        pi2.b(parcel, a);
    }
}

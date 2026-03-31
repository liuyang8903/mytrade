package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rp3;
import defpackage.rx1;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class RevokeAccessRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<RevokeAccessRequest> CREATOR = new j();
    private final rp3 m;
    private final Account n;
    private final String o;

    RevokeAccessRequest(List list, Account account, String str) {
        this.m = rp3.n(list);
        this.n = account;
        this.o = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof RevokeAccessRequest) {
            RevokeAccessRequest revokeAccessRequest = (RevokeAccessRequest) obj;
            rp3 rp3Var = this.m;
            int size = rp3Var.size();
            rp3 rp3Var2 = revokeAccessRequest.m;
            if (size == rp3Var2.size() && rp3Var.containsAll(rp3Var2) && rx1.a(this.n, revokeAccessRequest.n) && rx1.a(this.o, revokeAccessRequest.o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.o);
    }

    public Account m0() {
        return this.n;
    }

    public List n0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.x(parcel, 1, n0(), false);
        pi2.r(parcel, 2, m0(), i, false);
        pi2.t(parcel, 3, this.o, false);
        pi2.b(parcel, a);
    }
}

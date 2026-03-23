package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.n93;
import defpackage.sp1;
import defpackage.z72;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class RevokeAccessRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<RevokeAccessRequest> CREATOR = new j();
    private final n93 m;
    private final Account n;
    private final String o;

    RevokeAccessRequest(List list, Account account, String str) {
        this.m = n93.o(list);
        this.n = account;
        this.o = str;
    }

    public Account c0() {
        return this.n;
    }

    public List d0() {
        return this.m;
    }

    public boolean equals(Object obj) {
        if (obj instanceof RevokeAccessRequest) {
            RevokeAccessRequest revokeAccessRequest = (RevokeAccessRequest) obj;
            n93 n93Var = this.m;
            int size = n93Var.size();
            n93 n93Var2 = revokeAccessRequest.m;
            if (size == n93Var2.size() && n93Var.containsAll(n93Var2) && sp1.a(this.n, revokeAccessRequest.n) && sp1.a(this.o, revokeAccessRequest.o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.o);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.x(parcel, 1, d0(), false);
        z72.r(parcel, 2, c0(), i, false);
        z72.t(parcel, 3, this.o, false);
        z72.b(parcel, a);
    }
}

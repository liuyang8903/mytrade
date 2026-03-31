package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AccountChangeEventsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AccountChangeEventsRequest> CREATOR = new b();
    final int m;
    int n;
    String o;
    Account p;

    AccountChangeEventsRequest(int i, int i2, String str, Account account) {
        this.m = i;
        this.n = i2;
        this.o = str;
        if (account != null || TextUtils.isEmpty(str)) {
            this.p = account;
        } else {
            this.p = new Account(str, "com.google");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.l(parcel, 2, this.n);
        pi2.t(parcel, 3, this.o, false);
        pi2.r(parcel, 4, this.p, i, false);
        pi2.b(parcel, a);
    }
}

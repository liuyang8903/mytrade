package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public final class BeginSignInRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<BeginSignInRequest> CREATOR = new b();
    private final PasswordRequestOptions m;
    private final GoogleIdTokenRequestOptions n;
    private final String o;
    private final boolean p;
    private final int q;
    private final PasskeysRequestOptions r;
    private final PasskeyJsonRequestOptions s;
    private final boolean t;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    @Deprecated
    public static final class GoogleIdTokenRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<GoogleIdTokenRequestOptions> CREATOR = new f();
        private final boolean m;
        private final String n;
        private final String o;
        private final boolean p;
        private final String q;
        private final List r;
        private final boolean s;
        private final List t;

        GoogleIdTokenRequestOptions(boolean z, String str, String str2, boolean z2, String str3, List list, boolean z3, List list2) {
            boolean z4 = true;
            if (z2 && z3) {
                z4 = false;
            }
            x42.b(z4, "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.");
            this.m = z;
            if (z) {
                x42.m(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.n = str;
            this.o = str2;
            this.p = z2;
            Parcelable.Creator<BeginSignInRequest> creator = BeginSignInRequest.CREATOR;
            ArrayList arrayList = null;
            if (list != null && !list.isEmpty()) {
                arrayList = new ArrayList(list);
                Collections.sort(arrayList);
            }
            this.r = arrayList;
            this.q = str3;
            this.s = z3;
            this.t = list2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof GoogleIdTokenRequestOptions)) {
                return false;
            }
            GoogleIdTokenRequestOptions googleIdTokenRequestOptions = (GoogleIdTokenRequestOptions) obj;
            return this.m == googleIdTokenRequestOptions.m && rx1.a(this.n, googleIdTokenRequestOptions.n) && rx1.a(this.o, googleIdTokenRequestOptions.o) && this.p == googleIdTokenRequestOptions.p && rx1.a(this.q, googleIdTokenRequestOptions.q) && rx1.a(this.r, googleIdTokenRequestOptions.r) && this.s == googleIdTokenRequestOptions.s && rx1.a(this.t, googleIdTokenRequestOptions.t);
        }

        public int hashCode() {
            return rx1.b(Boolean.valueOf(this.m), this.n, this.o, Boolean.valueOf(this.p), this.q, this.r, Boolean.valueOf(this.s), this.t);
        }

        public boolean m0() {
            return this.p;
        }

        public List n0() {
            return this.t;
        }

        public List o0() {
            return this.r;
        }

        public String p0() {
            return this.q;
        }

        public String q0() {
            return this.o;
        }

        public String r0() {
            return this.n;
        }

        public boolean s0() {
            return this.m;
        }

        public boolean t0() {
            return this.s;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int a = pi2.a(parcel);
            pi2.c(parcel, 1, s0());
            pi2.t(parcel, 2, r0(), false);
            pi2.t(parcel, 3, q0(), false);
            pi2.c(parcel, 4, m0());
            pi2.t(parcel, 5, p0(), false);
            pi2.v(parcel, 6, o0(), false);
            pi2.c(parcel, 7, t0());
            pi2.x(parcel, 8, n0(), false);
            pi2.b(parcel, a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    @Deprecated
    public static final class PasskeyJsonRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<PasskeyJsonRequestOptions> CREATOR = new g();
        private final boolean m;
        private final String n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a {
            private boolean a = false;
            private String b;

            public PasskeyJsonRequestOptions a() {
                return new PasskeyJsonRequestOptions(this.a, this.b);
            }

            public a b(boolean z) {
                this.a = z;
                return this;
            }
        }

        PasskeyJsonRequestOptions(boolean z, String str) {
            if (z) {
                x42.l(str);
            }
            this.m = z;
            this.n = str;
        }

        public static a m0() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeyJsonRequestOptions)) {
                return false;
            }
            PasskeyJsonRequestOptions passkeyJsonRequestOptions = (PasskeyJsonRequestOptions) obj;
            return this.m == passkeyJsonRequestOptions.m && rx1.a(this.n, passkeyJsonRequestOptions.n);
        }

        public int hashCode() {
            return rx1.b(Boolean.valueOf(this.m), this.n);
        }

        public String n0() {
            return this.n;
        }

        public boolean o0() {
            return this.m;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int a2 = pi2.a(parcel);
            pi2.c(parcel, 1, o0());
            pi2.t(parcel, 2, n0(), false);
            pi2.b(parcel, a2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    @Deprecated
    public static final class PasskeysRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<PasskeysRequestOptions> CREATOR = new h();
        private final boolean m;
        private final byte[] n;
        private final String o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a {
            private boolean a = false;
            private byte[] b;
            private String c;

            public PasskeysRequestOptions a() {
                return new PasskeysRequestOptions(this.a, this.b, this.c);
            }

            public a b(boolean z) {
                this.a = z;
                return this;
            }
        }

        PasskeysRequestOptions(boolean z, byte[] bArr, String str) {
            if (z) {
                x42.l(bArr);
                x42.l(str);
            }
            this.m = z;
            this.n = bArr;
            this.o = str;
        }

        public static a m0() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeysRequestOptions)) {
                return false;
            }
            PasskeysRequestOptions passkeysRequestOptions = (PasskeysRequestOptions) obj;
            return this.m == passkeysRequestOptions.m && Arrays.equals(this.n, passkeysRequestOptions.n) && Objects.equals(this.o, passkeysRequestOptions.o);
        }

        public int hashCode() {
            return (Objects.hash(Boolean.valueOf(this.m), this.o) * 31) + Arrays.hashCode(this.n);
        }

        public byte[] n0() {
            return this.n;
        }

        public String o0() {
            return this.o;
        }

        public boolean p0() {
            return this.m;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int a2 = pi2.a(parcel);
            pi2.c(parcel, 1, p0());
            pi2.f(parcel, 2, n0(), false);
            pi2.t(parcel, 3, o0(), false);
            pi2.b(parcel, a2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    @Deprecated
    public static final class PasswordRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<PasswordRequestOptions> CREATOR = new i();
        private final boolean m;

        PasswordRequestOptions(boolean z) {
            this.m = z;
        }

        public boolean equals(Object obj) {
            return (obj instanceof PasswordRequestOptions) && this.m == ((PasswordRequestOptions) obj).m;
        }

        public int hashCode() {
            return rx1.b(Boolean.valueOf(this.m));
        }

        public boolean m0() {
            return this.m;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int a = pi2.a(parcel);
            pi2.c(parcel, 1, m0());
            pi2.b(parcel, a);
        }
    }

    BeginSignInRequest(PasswordRequestOptions passwordRequestOptions, GoogleIdTokenRequestOptions googleIdTokenRequestOptions, String str, boolean z, int i, PasskeysRequestOptions passkeysRequestOptions, PasskeyJsonRequestOptions passkeyJsonRequestOptions, boolean z2) {
        this.m = (PasswordRequestOptions) x42.l(passwordRequestOptions);
        this.n = (GoogleIdTokenRequestOptions) x42.l(googleIdTokenRequestOptions);
        this.o = str;
        this.p = z;
        this.q = i;
        if (passkeysRequestOptions == null) {
            PasskeysRequestOptions.a m0 = PasskeysRequestOptions.m0();
            m0.b(false);
            passkeysRequestOptions = m0.a();
        }
        this.r = passkeysRequestOptions;
        if (passkeyJsonRequestOptions == null) {
            PasskeyJsonRequestOptions.a m02 = PasskeyJsonRequestOptions.m0();
            m02.b(false);
            passkeyJsonRequestOptions = m02.a();
        }
        this.s = passkeyJsonRequestOptions;
        this.t = z2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BeginSignInRequest)) {
            return false;
        }
        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) obj;
        return rx1.a(this.m, beginSignInRequest.m) && rx1.a(this.n, beginSignInRequest.n) && rx1.a(this.r, beginSignInRequest.r) && rx1.a(this.s, beginSignInRequest.s) && rx1.a(this.o, beginSignInRequest.o) && this.p == beginSignInRequest.p && this.q == beginSignInRequest.q && this.t == beginSignInRequest.t;
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.r, this.s, this.o, Boolean.valueOf(this.p), Integer.valueOf(this.q), Boolean.valueOf(this.t));
    }

    public GoogleIdTokenRequestOptions m0() {
        return this.n;
    }

    public PasskeyJsonRequestOptions n0() {
        return this.s;
    }

    public PasskeysRequestOptions o0() {
        return this.r;
    }

    public PasswordRequestOptions p0() {
        return this.m;
    }

    public boolean q0() {
        return this.t;
    }

    public boolean r0() {
        return this.p;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.r(parcel, 1, p0(), i, false);
        pi2.r(parcel, 2, m0(), i, false);
        pi2.t(parcel, 3, this.o, false);
        pi2.c(parcel, 4, r0());
        pi2.l(parcel, 5, this.q);
        pi2.r(parcel, 6, o0(), i, false);
        pi2.r(parcel, 7, n0(), i, false);
        pi2.c(parcel, 8, q0());
        pi2.b(parcel, a);
    }
}

package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
            kw1.b(z4, "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.");
            this.m = z;
            if (z) {
                kw1.m(str, "serverClientId must be provided if Google ID tokens are requested");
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

        public boolean c0() {
            return this.p;
        }

        public List d0() {
            return this.t;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof GoogleIdTokenRequestOptions)) {
                return false;
            }
            GoogleIdTokenRequestOptions googleIdTokenRequestOptions = (GoogleIdTokenRequestOptions) obj;
            return this.m == googleIdTokenRequestOptions.m && sp1.a(this.n, googleIdTokenRequestOptions.n) && sp1.a(this.o, googleIdTokenRequestOptions.o) && this.p == googleIdTokenRequestOptions.p && sp1.a(this.q, googleIdTokenRequestOptions.q) && sp1.a(this.r, googleIdTokenRequestOptions.r) && this.s == googleIdTokenRequestOptions.s && sp1.a(this.t, googleIdTokenRequestOptions.t);
        }

        public List g0() {
            return this.r;
        }

        public String h0() {
            return this.q;
        }

        public int hashCode() {
            return sp1.b(Boolean.valueOf(this.m), this.n, this.o, Boolean.valueOf(this.p), this.q, this.r, Boolean.valueOf(this.s), this.t);
        }

        public String i0() {
            return this.o;
        }

        public String j0() {
            return this.n;
        }

        public boolean k0() {
            return this.m;
        }

        public boolean l0() {
            return this.s;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int a = z72.a(parcel);
            z72.c(parcel, 1, k0());
            z72.t(parcel, 2, j0(), false);
            z72.t(parcel, 3, i0(), false);
            z72.c(parcel, 4, c0());
            z72.t(parcel, 5, h0(), false);
            z72.v(parcel, 6, g0(), false);
            z72.c(parcel, 7, l0());
            z72.x(parcel, 8, d0(), false);
            z72.b(parcel, a);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    @Deprecated
    public static final class PasskeyJsonRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<PasskeyJsonRequestOptions> CREATOR = new g();
        private final boolean m;
        private final String n;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
                kw1.l(str);
            }
            this.m = z;
            this.n = str;
        }

        public static a c0() {
            return new a();
        }

        public String d0() {
            return this.n;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeyJsonRequestOptions)) {
                return false;
            }
            PasskeyJsonRequestOptions passkeyJsonRequestOptions = (PasskeyJsonRequestOptions) obj;
            return this.m == passkeyJsonRequestOptions.m && sp1.a(this.n, passkeyJsonRequestOptions.n);
        }

        public boolean g0() {
            return this.m;
        }

        public int hashCode() {
            return sp1.b(Boolean.valueOf(this.m), this.n);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int a2 = z72.a(parcel);
            z72.c(parcel, 1, g0());
            z72.t(parcel, 2, d0(), false);
            z72.b(parcel, a2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    @Deprecated
    public static final class PasskeysRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<PasskeysRequestOptions> CREATOR = new h();
        private final boolean m;
        private final byte[] n;
        private final String o;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
                kw1.l(bArr);
                kw1.l(str);
            }
            this.m = z;
            this.n = bArr;
            this.o = str;
        }

        public static a c0() {
            return new a();
        }

        public byte[] d0() {
            return this.n;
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

        public String g0() {
            return this.o;
        }

        public boolean h0() {
            return this.m;
        }

        public int hashCode() {
            return (Objects.hash(Boolean.valueOf(this.m), this.o) * 31) + Arrays.hashCode(this.n);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int a2 = z72.a(parcel);
            z72.c(parcel, 1, h0());
            z72.f(parcel, 2, d0(), false);
            z72.t(parcel, 3, g0(), false);
            z72.b(parcel, a2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    @Deprecated
    public static final class PasswordRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<PasswordRequestOptions> CREATOR = new i();
        private final boolean m;

        PasswordRequestOptions(boolean z) {
            this.m = z;
        }

        public boolean c0() {
            return this.m;
        }

        public boolean equals(Object obj) {
            return (obj instanceof PasswordRequestOptions) && this.m == ((PasswordRequestOptions) obj).m;
        }

        public int hashCode() {
            return sp1.b(Boolean.valueOf(this.m));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int a = z72.a(parcel);
            z72.c(parcel, 1, c0());
            z72.b(parcel, a);
        }
    }

    BeginSignInRequest(PasswordRequestOptions passwordRequestOptions, GoogleIdTokenRequestOptions googleIdTokenRequestOptions, String str, boolean z, int i, PasskeysRequestOptions passkeysRequestOptions, PasskeyJsonRequestOptions passkeyJsonRequestOptions, boolean z2) {
        this.m = (PasswordRequestOptions) kw1.l(passwordRequestOptions);
        this.n = (GoogleIdTokenRequestOptions) kw1.l(googleIdTokenRequestOptions);
        this.o = str;
        this.p = z;
        this.q = i;
        if (passkeysRequestOptions == null) {
            PasskeysRequestOptions.a c0 = PasskeysRequestOptions.c0();
            c0.b(false);
            passkeysRequestOptions = c0.a();
        }
        this.r = passkeysRequestOptions;
        if (passkeyJsonRequestOptions == null) {
            PasskeyJsonRequestOptions.a c02 = PasskeyJsonRequestOptions.c0();
            c02.b(false);
            passkeyJsonRequestOptions = c02.a();
        }
        this.s = passkeyJsonRequestOptions;
        this.t = z2;
    }

    public GoogleIdTokenRequestOptions c0() {
        return this.n;
    }

    public PasskeyJsonRequestOptions d0() {
        return this.s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BeginSignInRequest)) {
            return false;
        }
        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) obj;
        return sp1.a(this.m, beginSignInRequest.m) && sp1.a(this.n, beginSignInRequest.n) && sp1.a(this.r, beginSignInRequest.r) && sp1.a(this.s, beginSignInRequest.s) && sp1.a(this.o, beginSignInRequest.o) && this.p == beginSignInRequest.p && this.q == beginSignInRequest.q && this.t == beginSignInRequest.t;
    }

    public PasskeysRequestOptions g0() {
        return this.r;
    }

    public PasswordRequestOptions h0() {
        return this.m;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.r, this.s, this.o, Boolean.valueOf(this.p), Integer.valueOf(this.q), Boolean.valueOf(this.t));
    }

    public boolean i0() {
        return this.t;
    }

    public boolean j0() {
        return this.p;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.r(parcel, 1, h0(), i, false);
        z72.r(parcel, 2, c0(), i, false);
        z72.t(parcel, 3, this.o, false);
        z72.c(parcel, 4, j0());
        z72.l(parcel, 5, this.q);
        z72.r(parcel, 6, g0(), i, false);
        z72.r(parcel, 7, d0(), i, false);
        z72.c(parcel, 8, i0());
        z72.b(parcel, a);
    }
}

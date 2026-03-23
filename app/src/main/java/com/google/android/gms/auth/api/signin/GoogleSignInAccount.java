package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.q00;
import defpackage.ra0;
import defpackage.z72;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new c();
    public static final q00 z = ra0.d();
    final int m;
    private final String n;
    private final String o;
    private final String p;
    private final String q;
    private final Uri r;
    private String s;
    private final long t;
    private final String u;
    final List v;
    private final String w;
    private final String x;
    private final Set y = new HashSet();

    GoogleSignInAccount(int i, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, List list, String str7, String str8) {
        this.m = i;
        this.n = str;
        this.o = str2;
        this.p = str3;
        this.q = str4;
        this.r = uri;
        this.s = str5;
        this.t = j;
        this.u = str6;
        this.v = list;
        this.w = str7;
        this.x = str8;
    }

    public static GoogleSignInAccount n0(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l.longValue(), kw1.f(str7), new ArrayList((Collection) kw1.l(set)), str5, str6);
    }

    public static GoogleSignInAccount o0(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        Uri parse = !TextUtils.isEmpty(optString) ? Uri.parse(optString) : null;
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        GoogleSignInAccount n0 = n0(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, parse, Long.valueOf(parseLong), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        n0.s = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return n0;
    }

    public String c0() {
        return this.q;
    }

    public String d0() {
        return this.p;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.u.equals(this.u) && googleSignInAccount.l0().equals(l0());
    }

    public String g0() {
        return this.x;
    }

    public String h0() {
        return this.w;
    }

    public int hashCode() {
        return ((this.u.hashCode() + 527) * 31) + l0().hashCode();
    }

    public String i0() {
        return this.n;
    }

    public String j0() {
        return this.o;
    }

    public Uri k0() {
        return this.r;
    }

    public Set l0() {
        HashSet hashSet = new HashSet(this.v);
        hashSet.addAll(this.y);
        return hashSet;
    }

    public String m0() {
        return this.s;
    }

    public final String p0() {
        return this.u;
    }

    public final String q0() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (i0() != null) {
                jSONObject.put("id", i0());
            }
            if (j0() != null) {
                jSONObject.put("tokenId", j0());
            }
            if (d0() != null) {
                jSONObject.put("email", d0());
            }
            if (c0() != null) {
                jSONObject.put("displayName", c0());
            }
            if (h0() != null) {
                jSONObject.put("givenName", h0());
            }
            if (g0() != null) {
                jSONObject.put("familyName", g0());
            }
            Uri k0 = k0();
            if (k0 != null) {
                jSONObject.put("photoUrl", k0.toString());
            }
            if (m0() != null) {
                jSONObject.put("serverAuthCode", m0());
            }
            jSONObject.put("expirationTime", this.t);
            jSONObject.put("obfuscatedIdentifier", this.u);
            JSONArray jSONArray = new JSONArray();
            List list = this.v;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: u53
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).c0().compareTo(((Scope) obj2).c0());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.c0());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, this.m);
        z72.t(parcel, 2, i0(), false);
        z72.t(parcel, 3, j0(), false);
        z72.t(parcel, 4, d0(), false);
        z72.t(parcel, 5, c0(), false);
        z72.r(parcel, 6, k0(), i, false);
        z72.t(parcel, 7, m0(), false);
        z72.o(parcel, 8, this.t);
        z72.t(parcel, 9, this.u, false);
        z72.x(parcel, 10, this.v, false);
        z72.t(parcel, 11, h0(), false);
        z72.t(parcel, 12, g0(), false);
        z72.b(parcel, a);
    }
}

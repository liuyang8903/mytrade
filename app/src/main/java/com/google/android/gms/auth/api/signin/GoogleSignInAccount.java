package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.j10;
import defpackage.pc0;
import defpackage.pi2;
import defpackage.x42;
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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new c();
    public static final j10 z = pc0.d();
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

    public static GoogleSignInAccount v0(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l.longValue(), x42.f(str7), new ArrayList((Collection) x42.l(set)), str5, str6);
    }

    public static GoogleSignInAccount w0(String str) {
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
        GoogleSignInAccount v0 = v0(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, parse, Long.valueOf(parseLong), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        v0.s = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return v0;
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
        return googleSignInAccount.u.equals(this.u) && googleSignInAccount.t0().equals(t0());
    }

    public int hashCode() {
        return ((this.u.hashCode() + 527) * 31) + t0().hashCode();
    }

    public String m0() {
        return this.q;
    }

    public String n0() {
        return this.p;
    }

    public String o0() {
        return this.x;
    }

    public String p0() {
        return this.w;
    }

    public String q0() {
        return this.n;
    }

    public String r0() {
        return this.o;
    }

    public Uri s0() {
        return this.r;
    }

    public Set t0() {
        HashSet hashSet = new HashSet(this.v);
        hashSet.addAll(this.y);
        return hashSet;
    }

    public String u0() {
        return this.s;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.t(parcel, 2, q0(), false);
        pi2.t(parcel, 3, r0(), false);
        pi2.t(parcel, 4, n0(), false);
        pi2.t(parcel, 5, m0(), false);
        pi2.r(parcel, 6, s0(), i, false);
        pi2.t(parcel, 7, u0(), false);
        pi2.o(parcel, 8, this.t);
        pi2.t(parcel, 9, this.u, false);
        pi2.x(parcel, 10, this.v, false);
        pi2.t(parcel, 11, p0(), false);
        pi2.t(parcel, 12, o0(), false);
        pi2.b(parcel, a);
    }

    public final String x0() {
        return this.u;
    }

    public final String y0() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (q0() != null) {
                jSONObject.put("id", q0());
            }
            if (r0() != null) {
                jSONObject.put("tokenId", r0());
            }
            if (n0() != null) {
                jSONObject.put("email", n0());
            }
            if (m0() != null) {
                jSONObject.put("displayName", m0());
            }
            if (p0() != null) {
                jSONObject.put("givenName", p0());
            }
            if (o0() != null) {
                jSONObject.put("familyName", o0());
            }
            Uri s0 = s0();
            if (s0 != null) {
                jSONObject.put("photoUrl", s0.toString());
            }
            if (u0() != null) {
                jSONObject.put("serverAuthCode", u0());
            }
            jSONObject.put("expirationTime", this.t);
            jSONObject.put("obfuscatedIdentifier", this.u);
            JSONArray jSONArray = new JSONArray();
            List list = this.v;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: yl3
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).m0().compareTo(((Scope) obj2).m0());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.m0());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}

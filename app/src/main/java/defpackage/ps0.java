package defpackage;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import defpackage.ys0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class ps0 {
    private static final bf1 a = new bf1(2);
    private static final Comparator b = new Comparator() { // from class: ns0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ps0.a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface a {
        Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class b implements a {
        private final ContentProviderClient a;

        b(Context context, Uri uri) {
            this.a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // ps0.a
        public Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e) {
                Log.w("FontsProvider", "Unable to query the content provider", e);
                return null;
            }
        }

        @Override // ps0.a
        public void close() {
            ContentProviderClient contentProviderClient = this.a;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class c implements a {
        private final ContentProviderClient a;

        c(Context context, Uri uri) {
            this.a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // ps0.a
        public Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e) {
                Log.w("FontsProvider", "Unable to query the content provider", e);
                return null;
            }
        }

        @Override // ps0.a
        public void close() {
            ContentProviderClient contentProviderClient = this.a;
            if (contentProviderClient != null) {
                us0.a(contentProviderClient);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class d {
        String a;
        String b;
        List c;

        d(String str, String str2, List list) {
            this.a = str;
            this.b = str2;
            this.c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Objects.equals(this.a, dVar.a) && Objects.equals(this.b, dVar.b) && Objects.equals(this.c, dVar.c);
        }

        public int hashCode() {
            return Objects.hash(this.a, this.b, this.c);
        }
    }

    public static /* synthetic */ int a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i = 0; i < bArr.length; i++) {
            byte b2 = bArr[i];
            byte b3 = bArr2[i];
            if (b2 != b3) {
                return b2 - b3;
            }
        }
        return 0;
    }

    private static List b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    private static boolean c(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static List d(qs0 qs0Var, Resources resources) {
        return qs0Var.b() != null ? qs0Var.b() : xs0.c(resources, qs0Var.c());
    }

    static ys0.a e(Context context, List list, CancellationSignal cancellationSignal) {
        String h;
        Typeface h2;
        g33.c("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                qs0 qs0Var = (qs0) list.get(i);
                if (Build.VERSION.SDK_INT < 31 || (h2 = a63.h((h = qs0Var.h()))) == null || a63.j(h2) == null) {
                    ProviderInfo f = f(context.getPackageManager(), qs0Var, context.getResources());
                    if (f == null) {
                        return ys0.a.b(1, null);
                    }
                    arrayList.add(g(context, qs0Var, f.authority, cancellationSignal));
                } else {
                    arrayList.add(new ys0.b[]{new ys0.b(h, qs0Var.i())});
                }
            }
            return ys0.a.a(0, arrayList);
        } finally {
            g33.f();
        }
    }

    static ProviderInfo f(PackageManager packageManager, qs0 qs0Var, Resources resources) {
        g33.c("FontProvider.getProvider");
        try {
            List d2 = d(qs0Var, resources);
            d dVar = new d(qs0Var.e(), qs0Var.f(), d2);
            ProviderInfo providerInfo = (ProviderInfo) a.c(dVar);
            if (providerInfo != null) {
                return providerInfo;
            }
            String e = qs0Var.e();
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(e, 0);
            if (resolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + e);
            }
            if (!resolveContentProvider.packageName.equals(qs0Var.f())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + e + ", but package was not " + qs0Var.f());
            }
            List b2 = b(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(b2, b);
            for (int i = 0; i < d2.size(); i++) {
                ArrayList arrayList = new ArrayList((Collection) d2.get(i));
                Collections.sort(arrayList, b);
                if (c(b2, arrayList)) {
                    a.d(dVar, resolveContentProvider);
                    return resolveContentProvider;
                }
            }
            g33.f();
            return null;
        } finally {
            g33.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v2, types: [ps0$a] */
    static ys0.b[] g(Context context, qs0 qs0Var, String str, CancellationSignal cancellationSignal) {
        ?? r16;
        String[] strArr;
        a aVar;
        a aVar2;
        Uri withAppendedId;
        boolean z;
        g33.c("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            a a2 = os0.a(context, build);
            Cursor cursor = null;
            try {
                strArr = new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                g33.c("ContentQueryWrapper.query");
            } catch (Throwable th) {
                th = th;
                r16 = a2;
            }
            try {
                try {
                    cursor = a2.a(build, strArr, "query = ?", new String[]{qs0Var.g()}, null, cancellationSignal);
                    if (cursor == null || cursor.getCount() <= 0) {
                        aVar = a2;
                    } else {
                        int columnIndex = cursor.getColumnIndex("result_code");
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex2 = cursor.getColumnIndex("_id");
                        int columnIndex3 = cursor.getColumnIndex("file_id");
                        int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursor.getColumnIndex("font_weight");
                        int columnIndex6 = cursor.getColumnIndex("font_italic");
                        while (cursor.moveToNext()) {
                            int i = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                            int i2 = columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0;
                            if (columnIndex3 == -1) {
                                aVar2 = a2;
                                withAppendedId = ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                            } else {
                                aVar2 = a2;
                                withAppendedId = ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                            }
                            int i3 = columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400;
                            if (columnIndex6 != -1) {
                                z = true;
                                if (cursor.getInt(columnIndex6) == 1) {
                                    arrayList2.add(ys0.b.a(withAppendedId, i2, i3, z, i));
                                    a2 = aVar2;
                                }
                            }
                            z = false;
                            arrayList2.add(ys0.b.a(withAppendedId, i2, i3, z, i));
                            a2 = aVar2;
                        }
                        aVar = a2;
                        arrayList = arrayList2;
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    aVar.close();
                    return (ys0.b[]) arrayList.toArray(new ys0.b[0]);
                } finally {
                }
            } catch (Throwable th2) {
                th = th2;
                r16 = context;
                if (cursor != null) {
                    cursor.close();
                }
                r16.close();
                throw th;
            }
        } finally {
            g33.f();
        }
    }
}

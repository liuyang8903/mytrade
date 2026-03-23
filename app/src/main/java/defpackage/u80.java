package defpackage;

import android.content.Context;
import androidx.work.b;
import defpackage.br1;
import java.io.File;
import java.io.FilenameFilter;
import net.metaquotes.metatrader4.tools.SendCrashDumpWorker;
import net.metaquotes.metatrader4.tools.ZipFileWorker;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class u80 {
    public static /* synthetic */ boolean a(File file, String str) {
        return !str.endsWith(".zip");
    }

    public void b(Context context) {
        String[] list;
        StringBuilder f = ji2.f();
        if (f == null || (list = new File(f.toString()).list(new FilenameFilter() { // from class: t80
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return u80.a(file, str);
            }
        })) == null) {
            return;
        }
        i33 e = i33.e(context);
        for (String str : list) {
            e.a((br1) ((br1.a) new br1.a(ZipFileWorker.class).l(new b.a().h("FILE_PATH", ((Object) f) + str).a())).a()).b((br1) new br1.a(SendCrashDumpWorker.class).a()).a();
        }
    }
}

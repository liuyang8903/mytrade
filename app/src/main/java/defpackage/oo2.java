package defpackage;

import java.io.BufferedReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class oo2 {
    public static final long b(Reader reader, Writer writer, int i) {
        v11.e(reader, "<this>");
        v11.e(writer, "out");
        char[] cArr = new char[i];
        int read = reader.read(cArr);
        long j = 0;
        while (read >= 0) {
            writer.write(cArr, 0, read);
            j += read;
            read = reader.read(cArr);
        }
        return j;
    }

    public static /* synthetic */ long c(Reader reader, Writer writer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return b(reader, writer, i);
    }

    public static final void d(Reader reader, lr0 lr0Var) {
        v11.e(reader, "<this>");
        v11.e(lr0Var, "action");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            Iterator it = e(bufferedReader).iterator();
            while (it.hasNext()) {
                lr0Var.g(it.next());
            }
            qu2 qu2Var = qu2.a;
            v00.a(bufferedReader, null);
        } finally {
        }
    }

    public static final vb2 e(BufferedReader bufferedReader) {
        v11.e(bufferedReader, "<this>");
        return wb2.c(new a71(bufferedReader));
    }

    public static final List f(Reader reader) {
        v11.e(reader, "<this>");
        final ArrayList arrayList = new ArrayList();
        d(reader, new lr0() { // from class: no2
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                qu2 g;
                g = oo2.g(arrayList, (String) obj);
                return g;
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 g(ArrayList arrayList, String str) {
        v11.e(str, "it");
        arrayList.add(str);
        return qu2.a;
    }

    public static final String h(Reader reader) {
        v11.e(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        c(reader, stringWriter, 0, 2, null);
        String stringWriter2 = stringWriter.toString();
        v11.d(stringWriter2, "toString(...)");
        return stringWriter2;
    }
}

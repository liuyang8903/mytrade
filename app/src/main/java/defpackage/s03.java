package defpackage;

import java.io.BufferedReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class s03 {
    public static final long b(Reader reader, Writer writer, int i) {
        k61.e(reader, "<this>");
        k61.e(writer, "out");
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
            i = Segment.SIZE;
        }
        return b(reader, writer, i);
    }

    public static final void d(Reader reader, nv0 nv0Var) {
        k61.e(reader, "<this>");
        k61.e(nv0Var, "action");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, Segment.SIZE);
        try {
            Iterator it = e(bufferedReader).iterator();
            while (it.hasNext()) {
                nv0Var.invoke(it.next());
            }
            b83 b83Var = b83.a;
            q10.a(bufferedReader, null);
        } finally {
        }
    }

    public static final um2 e(BufferedReader bufferedReader) {
        k61.e(bufferedReader, "<this>");
        return xm2.e(new zb1(bufferedReader));
    }

    public static final List f(Reader reader) {
        k61.e(reader, "<this>");
        final ArrayList arrayList = new ArrayList();
        d(reader, new nv0() { // from class: r03
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 g;
                g = s03.g(arrayList, (String) obj);
                return g;
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 g(ArrayList arrayList, String str) {
        k61.e(str, "it");
        arrayList.add(str);
        return b83.a;
    }

    public static final String h(Reader reader) {
        k61.e(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        c(reader, stringWriter, 0, 2, null);
        String stringWriter2 = stringWriter.toString();
        k61.d(stringWriter2, "toString(...)");
        return stringWriter2;
    }
}

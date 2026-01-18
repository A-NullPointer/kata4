package appllication.persistence.io;

import domain.persistence.io.Reader;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;

public class ZipFromUrlReader implements Reader {

    private final URL url;

    public ZipFromUrlReader(URL url) {
        this.url = url;
    }

    @Override
    public Stream<String> readAllLines() {
        try {
            InputStream is = url.openConnection().getInputStream();
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            new GZIPInputStream(
                                    new BufferedInputStream(is))));

            // El stream se cierra cuando se termina de consumir
            return reader.lines().onClose(() -> {
                try {
                    reader.close();
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                }
            });

        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

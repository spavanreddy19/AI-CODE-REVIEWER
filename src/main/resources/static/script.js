async function reviewCode() {

    const code =
        document.getElementById("code").value;

    const response = await fetch(
        "http://localhost:9090/review",
        {
            method: "POST",

            headers: {
                "Content-Type": "text/plain"
            },

            body: code
        }
    );

    const data = await response.text();

    document.getElementById("result")
        .innerText = data;
}

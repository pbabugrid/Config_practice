
{
    "openapi": "3.1.0",
    "info": {
        "title": "OpenAPI definition",
        "version": "v0"
    },
    "servers": [
        {
            "url": "http://localhost:8080",
            "description": "Generated server url"
        }
    ],
    "paths": {
        "/{name}": {
            "get": {
                "tags": [
                    "home"
                ],
                "description": "Accessing the path variables",
                "operationId": "getname",
                "parameters": [
                    {
                        "name": "name",
                        "in": "path",
                        "description": "Name to display ",
                        "required": true,
                        "schema": {
                            "type": "string"
                        }
                    }
                ],
                "responses": {
                    "200": {
                        "description": "OK",
                        "content": {
                            "*/*": {
                                "schema": {
                                    "type": "string"
                                }
                            }
                        }
                    }
                }
            }
        },
        "/string": {
            "get": {
                "tags": [
                    "home"
                ],
                "summary": "Testing the GetString method",
                "operationId": "getstring",
                "responses": {
                    "200": {
                        "description": "OK",
                        "content": {
                            "*/*": {
                                "schema": {
                                    "type": "string"
                                }
                            }
                        }
                    }
                }
            }
        },
        "/names": {
            "get": {
                "tags": [
                    "home"
                ],
                "description": "Getting the names from the properties file",
                "operationId": "getnames",
                "responses": {
                    "200": {
                        "description": "OK",
                        "content": {
                            "*/*": {
                                "schema": {
                                    "type": "array",
                                    "items": {
                                        "type": "string"
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        "/dates": {
            "get": {
                "tags": [
                    "home"
                ],
                "description": "Getting the Date from the Properties file",
                "operationId": "getdateformat",
                "responses": {
                    "200": {
                        "description": "OK",
                        "content": {
                            "*/*": {
                                "schema": {
                                    "type": "string"
                                }
                            }
                        }
                    }
                }
            }
        }
    },
    "components": {}
}
